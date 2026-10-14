package com.acme.finance.credit.collateral.collateralbundle;

import com.acme.finance.kit.text.Text;

/** A legacy collateral request. Its code is unique within a tenant. */
public final class LegacyCollateralRequest {
    private String code;
    private String name;
    private final String source;
    private final String checksum;
    private final String category;
    private int version;
    private LegacyCollateralRequestStatus status;

    public LegacyCollateralRequest(
            String code,
            String name,
            String source,
            String checksum,
            String category,
            int version,
            LegacyCollateralRequestStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.checksum = checksum;
        this.category = category;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSource() {
        return source;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getCategory() {
        return category;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public LegacyCollateralRequestStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyCollateralRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyCollateralRequestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LegacyCollateralRequestStatus.IN_REVIEW || next == LegacyCollateralRequestStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == LegacyCollateralRequestStatus.REOPENED || next == LegacyCollateralRequestStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == LegacyCollateralRequestStatus.REOPENED;
            }
            case REOPENED -> {
                return next == LegacyCollateralRequestStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(LegacyCollateralRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy collateral request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return (double) version;
    }

    public LegacyCollateralRequest copy() {
        return new LegacyCollateralRequest(code, name, source, checksum, category, version, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
