package com.acme.finance.investor.commitment.allocation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a commitment plan and its current status. */
public final class CommitmentPlan {
    private final String code;
    private final String name;
    private int endsAt;
    private final String label;
    private final int valueDate;
    private final String externalRef;
    private final double weight;
    private final double fxRate;
    private final Map<String, String> attributes;
    private final String checksum;
    private CommitmentPlanStatus status;

    public CommitmentPlan(
            String code,
            String name,
            int endsAt,
            String label,
            int valueDate,
            String externalRef,
            double weight,
            double fxRate,
            Map<String, String> attributes,
            String checksum,
            CommitmentPlanStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.label = label;
        this.valueDate = valueDate;
        this.externalRef = externalRef;
        this.weight = weight;
        this.fxRate = fxRate;
        this.attributes = attributes;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getLabel() {
        return label;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getWeight() {
        return weight;
    }

    public double getFxRate() {
        return fxRate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getChecksum() {
        return checksum;
    }

    public CommitmentPlanStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentPlanStatus status) {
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

    public boolean canMoveTo(CommitmentPlanStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == CommitmentPlanStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CommitmentPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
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

    public double weightedValue() {
        return Math.round((fxRate + (double) endsAt) * 100.0) / 100.0;
    }

    public CommitmentPlan copy() {
        return new CommitmentPlan(
                code,
                name,
                endsAt,
                label,
                valueDate,
                externalRef,
                weight,
                fxRate,
                attributes,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
