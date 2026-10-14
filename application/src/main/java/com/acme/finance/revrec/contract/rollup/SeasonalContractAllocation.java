package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One seasonal contract allocation, with what the planners need to act on it. */
public final class SeasonalContractAllocation {
    private final String code;
    private final String label;
    private int version;
    private int startsAt;
    private final String segment;
    private final Map<String, String> attributes;
    private final double approvalLimit;
    private final double fxRate;
    private final String name;
    private SeasonalContractAllocationStatus status;

    public SeasonalContractAllocation(
            String code,
            String label,
            int version,
            int startsAt,
            String segment,
            Map<String, String> attributes,
            double approvalLimit,
            double fxRate,
            String name,
            SeasonalContractAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.startsAt = startsAt;
        this.segment = segment;
        this.attributes = attributes;
        this.approvalLimit = approvalLimit;
        this.fxRate = fxRate;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getSegment() {
        return segment;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getName() {
        return name;
    }

    public SeasonalContractAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalContractAllocationStatus status) {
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

    public boolean canMoveTo(SeasonalContractAllocationStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == SeasonalContractAllocationStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == SeasonalContractAllocationStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalContractAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal contract allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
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

    public double projectedTotal() {
        return Math.round((double) version * fxRate * 100.0) / 100.0;
    }

    public SeasonalContractAllocation copy() {
        return new SeasonalContractAllocation(
                code,
                label,
                version,
                startsAt,
                segment,
                attributes,
                approvalLimit,
                fxRate,
                name,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
