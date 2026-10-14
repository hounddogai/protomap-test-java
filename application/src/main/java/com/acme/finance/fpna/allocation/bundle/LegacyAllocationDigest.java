package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.kit.text.Text;

/** The record of a legacy allocation digest and its current status. */
public final class LegacyAllocationDigest {
    private String code;
    private final String name;
    private final String summary;
    private final double threshold;
    private String phone;
    private final int graceDays;
    private int valueDate;
    private int updatedAt;
    private final double amount;
    private final double ceiling;
    private final String currency;
    private LegacyAllocationDigestStatus status;

    public LegacyAllocationDigest(
            String code,
            String name,
            String summary,
            double threshold,
            String phone,
            int graceDays,
            int valueDate,
            int updatedAt,
            double amount,
            double ceiling,
            String currency,
            LegacyAllocationDigestStatus status) {
        this.code = code;
        this.name = name;
        this.summary = summary;
        this.threshold = threshold;
        this.phone = phone;
        this.graceDays = graceDays;
        this.valueDate = valueDate;
        this.updatedAt = updatedAt;
        this.amount = amount;
        this.ceiling = ceiling;
        this.currency = currency;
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

    public String getSummary() {
        return summary;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getAmount() {
        return amount;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getCurrency() {
        return currency;
    }

    public LegacyAllocationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyAllocationDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyAllocationDigestStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LegacyAllocationDigestStatus.DRAINING;
            }
            case WARMING -> {
                return next == LegacyAllocationDigestStatus.READY || next == LegacyAllocationDigestStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == LegacyAllocationDigestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(LegacyAllocationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy allocation digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netExposure() {
        return Math.round((ceiling - threshold) * 100.0) / 100.0;
    }

    public LegacyAllocationDigest copy() {
        return new LegacyAllocationDigest(
                code,
                name,
                summary,
                threshold,
                phone,
                graceDays,
                valueDate,
                updatedAt,
                amount,
                ceiling,
                currency,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
