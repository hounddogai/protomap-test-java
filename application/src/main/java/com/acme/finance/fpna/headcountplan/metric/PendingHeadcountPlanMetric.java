package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A pending headcount plan metric as the headcount plan team keeps it. */
public final class PendingHeadcountPlanMetric {
    private final String code;
    private final String name;
    private final List<String> tags;
    private final String externalRef;
    private final String timezone;
    private final String reviewer;
    private final String fiscalPeriod;
    private final int quantity;
    private PendingHeadcountPlanMetricStatus status;

    public PendingHeadcountPlanMetric(
            String code,
            String name,
            List<String> tags,
            String externalRef,
            String timezone,
            String reviewer,
            String fiscalPeriod,
            int quantity,
            PendingHeadcountPlanMetricStatus status) {
        this.code = code;
        this.name = name;
        this.tags = tags;
        this.externalRef = externalRef;
        this.timezone = timezone;
        this.reviewer = reviewer;
        this.fiscalPeriod = fiscalPeriod;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getQuantity() {
        return quantity;
    }

    public PendingHeadcountPlanMetricStatus getStatus() {
        return status;
    }

    public void setStatus(PendingHeadcountPlanMetricStatus status) {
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

    public boolean canMoveTo(PendingHeadcountPlanMetricStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == PendingHeadcountPlanMetricStatus.REJECTED || next == PendingHeadcountPlanMetricStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == PendingHeadcountPlanMetricStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PendingHeadcountPlanMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending headcount plan metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public PendingHeadcountPlanMetric copy() {
        return new PendingHeadcountPlanMetric(
                code,
                name,
                tags,
                externalRef,
                timezone,
                reviewer,
                fiscalPeriod,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
