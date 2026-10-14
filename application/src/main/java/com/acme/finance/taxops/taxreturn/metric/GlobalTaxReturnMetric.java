package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One global tax return metric, with what the planners need to act on it. */
public final class GlobalTaxReturnMetric {
    private final String code;
    private final String label;
    private final double score;
    private final int limit;
    private final List<String> tags;
    private final double budget;
    private final String externalRef;
    private final int quantity;
    private final int sequence;
    private GlobalTaxReturnMetricStatus status;

    public GlobalTaxReturnMetric(
            String code,
            String label,
            double score,
            int limit,
            List<String> tags,
            double budget,
            String externalRef,
            int quantity,
            int sequence,
            GlobalTaxReturnMetricStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.limit = limit;
        this.tags = tags;
        this.budget = budget;
        this.externalRef = externalRef;
        this.quantity = quantity;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getScore() {
        return score;
    }

    public int getLimit() {
        return limit;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getBudget() {
        return budget;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getSequence() {
        return sequence;
    }

    public GlobalTaxReturnMetricStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalTaxReturnMetricStatus status) {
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

    public boolean canMoveTo(GlobalTaxReturnMetricStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(GlobalTaxReturnMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global tax return metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedLoad() {
        return Math.round(((double) limit + (double) quantity) * 100.0) / 100.0;
    }

    public GlobalTaxReturnMetric copy() {
        return new GlobalTaxReturnMetric(
                code,
                label,
                score,
                limit,
                tags,
                budget,
                externalRef,
                quantity,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
