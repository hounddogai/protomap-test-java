package com.acme.finance.fpna.planversion.profile;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One capped plan version profile, with what the planners need to act on it. */
public final class CappedPlanVersionProfile {
    private final String code;
    private String label;
    private String fiscalPeriod;
    private final double floorValue;
    private final int batchSize;
    private final Map<String, String> attributes;
    private final double discount;
    private final double threshold;
    private final double amount;
    private CappedPlanVersionProfileStatus status;

    public CappedPlanVersionProfile(
            String code,
            String label,
            String fiscalPeriod,
            double floorValue,
            int batchSize,
            Map<String, String> attributes,
            double discount,
            double threshold,
            double amount,
            CappedPlanVersionProfileStatus status) {
        this.code = code;
        this.label = label;
        this.fiscalPeriod = fiscalPeriod;
        this.floorValue = floorValue;
        this.batchSize = batchSize;
        this.attributes = attributes;
        this.discount = discount;
        this.threshold = threshold;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getDiscount() {
        return discount;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getAmount() {
        return amount;
    }

    public CappedPlanVersionProfileStatus getStatus() {
        return status;
    }

    public void setStatus(CappedPlanVersionProfileStatus status) {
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

    public boolean canMoveTo(CappedPlanVersionProfileStatus next) {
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
                return next == CappedPlanVersionProfileStatus.REJECTED || next == CappedPlanVersionProfileStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == CappedPlanVersionProfileStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(CappedPlanVersionProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped plan version profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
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

    public double netLoad() {
        return Math.round(((double) batchSize + discount) * 100.0) / 100.0;
    }

    public CappedPlanVersionProfile copy() {
        return new CappedPlanVersionProfile(
                code,
                label,
                fiscalPeriod,
                floorValue,
                batchSize,
                attributes,
                discount,
                threshold,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
