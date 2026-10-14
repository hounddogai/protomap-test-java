package com.acme.finance.regreport.template.draft;

import java.util.HashMap;

public final class FallbackTemplateRecords {
    private FallbackTemplateRecords() {}

    /** Starts a fallback template record in status requested. */
    public static FallbackTemplateRecord newFallbackTemplateRecord(String code, String name) {
        return new FallbackTemplateRecord(
                code,
                name,
                0,
                0.0,
                "",
                new HashMap<>(),
                false,
                FallbackTemplateRecordStatus.REQUESTED);
    }
}
