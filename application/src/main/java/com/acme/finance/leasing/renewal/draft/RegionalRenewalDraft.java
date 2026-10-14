package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.text.Text;

/** One regional renewal draft, with what the planners need to act on it. */
public final class RegionalRenewalDraft {
    private String code;
    private String label;
    private final String ownerId;
    private double exposure;
    private int createdAt;
    private double floorValue;
    private RegionalRenewalDraftStatus status;

    public RegionalRenewalDraft(
            String code,
            String label,
            String ownerId,
            double exposure,
            int createdAt,
            double floorValue,
            RegionalRenewalDraftStatus status) {
        this.code = code;
        this.label = label;
        this.ownerId = ownerId;
        this.exposure = exposure;
        this.createdAt = createdAt;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public RegionalRenewalDraftStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalRenewalDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalRenewalDraftStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == RegionalRenewalDraftStatus.ACTIVE || next == RegionalRenewalDraftStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == RegionalRenewalDraftStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RegionalRenewalDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional renewal draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "regional renewal draft", code);
    }

    public double effectiveLoad() {
        return Math.round((floorValue - exposure) * 100.0) / 100.0;
    }

    public RegionalRenewalDraft copy() {
        return new RegionalRenewalDraft(code, label, ownerId, exposure, createdAt, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
