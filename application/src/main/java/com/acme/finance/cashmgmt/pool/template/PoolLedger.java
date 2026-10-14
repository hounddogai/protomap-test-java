package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a pool ledger and its current status. */
public final class PoolLedger {
    private final String code;
    private final String label;
    private int endsAt;
    private final int graceDays;
    private final double discount;
    private final int retries;
    private final String costCenter;
    private final Map<String, String> attributes;
    private PoolLedgerStatus status;

    public PoolLedger(
            String code,
            String label,
            int endsAt,
            int graceDays,
            double discount,
            int retries,
            String costCenter,
            Map<String, String> attributes,
            PoolLedgerStatus status) {
        this.code = code;
        this.label = label;
        this.endsAt = endsAt;
        this.graceDays = graceDays;
        this.discount = discount;
        this.retries = retries;
        this.costCenter = costCenter;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getDiscount() {
        return discount;
    }

    public int getRetries() {
        return retries;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public PoolLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(PoolLedgerStatus status) {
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

    public boolean canMoveTo(PoolLedgerStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PoolLedgerStatus.REVOKED;
            }
            case GRANTED -> {
                return next == PoolLedgerStatus.REVOKED || next == PoolLedgerStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == PoolLedgerStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PoolLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double adjustedVolume() {
        return Math.round(((double) graceDays - (double) retries) * 100.0) / 100.0;
    }

    public PoolLedger copy() {
        return new PoolLedger(code, label, endsAt, graceDays, discount, retries, costCenter, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
