package com.acme.finance.spendctl.vendorspend.exception;

import com.acme.finance.kit.text.Text;

/** One legacy vendor spend record, with what the planners need to act on it. */
public final class LegacyVendorSpendRecord {
    private final String code;
    private final String title;
    private final boolean visible;
    private final double minimum;
    private final boolean active;
    private final int attempts;
    private final double taxRate;
    private final String description;
    private final String timezone;
    private LegacyVendorSpendRecordStatus status;

    public LegacyVendorSpendRecord(
            String code,
            String title,
            boolean visible,
            double minimum,
            boolean active,
            int attempts,
            double taxRate,
            String description,
            String timezone,
            LegacyVendorSpendRecordStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.minimum = minimum;
        this.active = active;
        this.attempts = attempts;
        this.taxRate = taxRate;
        this.description = description;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getMinimum() {
        return minimum;
    }

    public boolean isActive() {
        return active;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getDescription() {
        return description;
    }

    public String getTimezone() {
        return timezone;
    }

    public LegacyVendorSpendRecordStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyVendorSpendRecordStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyVendorSpendRecordStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == LegacyVendorSpendRecordStatus.REJECTED || next == LegacyVendorSpendRecordStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == LegacyVendorSpendRecordStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LegacyVendorSpendRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy vendor spend record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedVolume() {
        return Math.round(taxRate * minimum * 100.0) / 100.0;
    }

    public LegacyVendorSpendRecord copy() {
        return new LegacyVendorSpendRecord(
                code,
                title,
                visible,
                minimum,
                active,
                attempts,
                taxRate,
                description,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
