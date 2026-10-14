package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.text.Text;

/** The record of a weighted receipt rule and its current status. */
public final class WeightedReceiptRule {
    private final String code;
    private String name;
    private int graceDays;
    private final String channel;
    private final double budget;
    private final String checksum;
    private int endsAt;
    private final boolean pinned;
    private final String timezone;
    private final String unit;
    private int version;
    private WeightedReceiptRuleStatus status;

    public WeightedReceiptRule(
            String code,
            String name,
            int graceDays,
            String channel,
            double budget,
            String checksum,
            int endsAt,
            boolean pinned,
            String timezone,
            String unit,
            int version,
            WeightedReceiptRuleStatus status) {
        this.code = code;
        this.name = name;
        this.graceDays = graceDays;
        this.channel = channel;
        this.budget = budget;
        this.checksum = checksum;
        this.endsAt = endsAt;
        this.pinned = pinned;
        this.timezone = timezone;
        this.unit = unit;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getChannel() {
        return channel;
    }

    public double getBudget() {
        return budget;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getUnit() {
        return unit;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public WeightedReceiptRuleStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedReceiptRuleStatus status) {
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

    public boolean canMoveTo(WeightedReceiptRuleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == WeightedReceiptRuleStatus.REVOKED || next == WeightedReceiptRuleStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == WeightedReceiptRuleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(WeightedReceiptRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted receipt rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedVolume() {
        return Math.round(((double) graceDays - (double) endsAt) * 100.0) / 100.0;
    }

    public WeightedReceiptRule copy() {
        return new WeightedReceiptRule(
                code,
                name,
                graceDays,
                channel,
                budget,
                checksum,
                endsAt,
                pinned,
                timezone,
                unit,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
