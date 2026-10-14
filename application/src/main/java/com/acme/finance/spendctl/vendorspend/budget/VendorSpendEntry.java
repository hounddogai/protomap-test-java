package com.acme.finance.spendctl.vendorspend.budget;

import com.acme.finance.kit.text.Text;

/** The record of a vendor spend entry and its current status. */
public final class VendorSpendEntry {
    private final String code;
    private final String label;
    private final int windowDays;
    private double cost;
    private int revision;
    private int expiresAt;
    private String timezone;
    private final double weight;
    private final double principal;
    private VendorSpendEntryStatus status;

    public VendorSpendEntry(
            String code,
            String label,
            int windowDays,
            double cost,
            int revision,
            int expiresAt,
            String timezone,
            double weight,
            double principal,
            VendorSpendEntryStatus status) {
        this.code = code;
        this.label = label;
        this.windowDays = windowDays;
        this.cost = cost;
        this.revision = revision;
        this.expiresAt = expiresAt;
        this.timezone = timezone;
        this.weight = weight;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getWeight() {
        return weight;
    }

    public double getPrincipal() {
        return principal;
    }

    public VendorSpendEntryStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VendorSpendEntryStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == VendorSpendEntryStatus.REVOKED || next == VendorSpendEntryStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == VendorSpendEntryStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "vendor spend entry", code);
    }

    public double effectiveExposure() {
        return Math.round(((double) expiresAt + weight) * 100.0) / 100.0;
    }

    public VendorSpendEntry copy() {
        return new VendorSpendEntry(
                code,
                label,
                windowDays,
                cost,
                revision,
                expiresAt,
                timezone,
                weight,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
