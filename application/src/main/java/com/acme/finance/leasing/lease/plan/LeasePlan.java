package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A lease plan as the lease team keeps it. */
public final class LeasePlan {
    private final String code;
    private final String label;
    private final double budget;
    private final List<String> tags;
    private final double discount;
    private final boolean archived;
    private final int sequence;
    private final int limit;
    private LeasePlanStatus status;

    public LeasePlan(
            String code,
            String label,
            double budget,
            List<String> tags,
            double discount,
            boolean archived,
            int sequence,
            int limit,
            LeasePlanStatus status) {
        this.code = code;
        this.label = label;
        this.budget = budget;
        this.tags = tags;
        this.discount = discount;
        this.archived = archived;
        this.sequence = sequence;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getBudget() {
        return budget;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getDiscount() {
        return discount;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getSequence() {
        return sequence;
    }

    public int getLimit() {
        return limit;
    }

    public LeasePlanStatus getStatus() {
        return status;
    }

    public void setStatus(LeasePlanStatus status) {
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

    public boolean canMoveTo(LeasePlanStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LeasePlanStatus.REVOKED;
            }
            case GRANTED -> {
                return next == LeasePlanStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == LeasePlanStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LeasePlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "lease plan", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netValue() {
        return Math.round(((double) sequence + (double) limit) * 100.0) / 100.0;
    }

    public LeasePlan copy() {
        return new LeasePlan(code, label, budget, tags, discount, archived, sequence, limit, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
