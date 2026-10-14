package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A plan version mapping. Its code is unique within a tenant. */
public final class PlanVersionMapping {
    private final String code;
    private final String name;
    private final int valueDate;
    private final double minimum;
    private final String channel;
    private final String timezone;
    private final Map<String, String> attributes;
    private final double interestRate;
    private final double taxRate;
    private final double approvalLimit;
    private PlanVersionMappingStatus status;

    public PlanVersionMapping(
            String code,
            String name,
            int valueDate,
            double minimum,
            String channel,
            String timezone,
            Map<String, String> attributes,
            double interestRate,
            double taxRate,
            double approvalLimit,
            PlanVersionMappingStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.minimum = minimum;
        this.channel = channel;
        this.timezone = timezone;
        this.attributes = attributes;
        this.interestRate = interestRate;
        this.taxRate = taxRate;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getChannel() {
        return channel;
    }

    public String getTimezone() {
        return timezone;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public PlanVersionMappingStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PlanVersionMappingStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == PlanVersionMappingStatus.PUBLISHED || next == PlanVersionMappingStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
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

    public double weightedLoad() {
        return Math.round((approvalLimit - minimum) * 100.0) / 100.0;
    }

    public PlanVersionMapping copy() {
        return new PlanVersionMapping(
                code,
                name,
                valueDate,
                minimum,
                channel,
                timezone,
                attributes,
                interestRate,
                taxRate,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
