// SPDX-License-Identifier: Apache-2.0

package com.android.settings.deviceinfo.firmwareversion;

import android.content.Context;
import android.os.SystemProperties;

import com.android.settings.core.BasePreferenceController;

public class DescartesVersionPreferenceController extends BasePreferenceController {
    private static final String VERSION_PROPERTY = "ro.descartes.version";

    public DescartesVersionPreferenceController(Context context, String key) {
        super(context, key);
    }

    @Override
    public int getAvailabilityStatus() {
        return SystemProperties.get(VERSION_PROPERTY).isEmpty() ? UNSUPPORTED_ON_DEVICE : AVAILABLE;
    }

    @Override
    public CharSequence getSummary() {
        return SystemProperties.get(VERSION_PROPERTY);
    }
}
