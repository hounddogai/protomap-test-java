package com.acme.finance.credit.rating.budget;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A batched rating budget. Its code is unique within a tenant. */
public final class BatchedRatingBudget {
    private final String code;
    private final String label;
    private final String description;
    private final boolean active;
    private final boolean approved;
    private final List<String> tags;
    private final int limit;
    private int createdAt;
    private final int priority;
    private BatchedRatingBudgetStatus status;

    public BatchedRatingBudget(
            String code,
            String label,
            String description,
            boolean active,
            boolean approved,
            List<String> tags,
            int limit,
            int createdAt,
            int priority,
            BatchedRatingBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.active = active;
        this.approved = approved;
        this.tags = tags;
        this.limit = limit;
        this.createdAt = createdAt;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getDescription() {
        return description;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isApproved() {
        return approved;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getLimit() {
        return limit;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getPriority() {
        return priority;
    }

    public BatchedRatingBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedRatingBudgetStatus status) {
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

    public boolean canMoveTo(BatchedRatingBudgetStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BatchedRatingBudgetStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == BatchedRatingBudgetStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(BatchedRatingBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched rating budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netTotal() {
        return Math.round(((double) limit - (double) priority) * 100.0) / 100.0;
    }

    public BatchedRatingBudget copy() {
        return new BatchedRatingBudget(
                code,
                label,
                description,
                active,
                approved,
                tags,
                limit,
                createdAt,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
