package com.acme.finance.regreport.template.manifest;

/** Where a fallback template manifest is in its life cycle. */
public enum FallbackTemplateManifestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackTemplateManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
