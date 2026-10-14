package com.acme.finance.spendctl.receipt.plan;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A seasonal receipt plan. Its code is unique within a tenant. */
public final class SeasonalReceiptPlan {
    private final String code;
    private final String title;
    private final String ledgerCode;
    private final String costCenter;
    private final boolean active;
    private final int capacity;
    private final int sequence;
    private final Map<String, String> attributes;
    private final double fxRate;
    private SeasonalReceiptPlanStatus status;

    public SeasonalReceiptPlan(
            String code,
            String title,
            String ledgerCode,
            String costCenter,
            boolean active,
            int capacity,
            int sequence,
            Map<String, String> attributes,
            double fxRate,
            SeasonalReceiptPlanStatus status) {
        this.code = code;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.costCenter = costCenter;
        this.active = active;
        this.capacity = capacity;
        this.sequence = sequence;
        this.attributes = attributes;
        this.fxRate = fxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public boolean isActive() {
        return active;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getSequence() {
        return sequence;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getFxRate() {
        return fxRate;
    }

    public SeasonalReceiptPlanStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalReceiptPlanStatus status) {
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

    public boolean canMoveTo(SeasonalReceiptPlanStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == SeasonalReceiptPlanStatus.APPROVED || next == SeasonalReceiptPlanStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalReceiptPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal receipt plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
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

    public double netVolume() {
        return Math.round(((double) capacity - fxRate) * 100.0) / 100.0;
    }

    public SeasonalReceiptPlan copy() {
        return new SeasonalReceiptPlan(
                code,
                title,
                ledgerCode,
                costCenter,
                active,
                capacity,
                sequence,
                attributes,
                fxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
