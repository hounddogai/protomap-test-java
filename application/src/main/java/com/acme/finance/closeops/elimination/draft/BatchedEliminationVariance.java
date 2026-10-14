package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a batched elimination variance and its current status. */
public final class BatchedEliminationVariance {
    private String code;
    private final String name;
    private double approvalLimit;
    private final double exposure;
    private final double budget;
    private final List<String> tags;
    private final boolean approved;
    private BatchedEliminationVarianceStatus status;

    public BatchedEliminationVariance(
            String code,
            String name,
            double approvalLimit,
            double exposure,
            double budget,
            List<String> tags,
            boolean approved,
            BatchedEliminationVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.approvalLimit = approvalLimit;
        this.exposure = exposure;
        this.budget = budget;
        this.tags = tags;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public double getExposure() {
        return exposure;
    }

    public double getBudget() {
        return budget;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isApproved() {
        return approved;
    }

    public BatchedEliminationVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedEliminationVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedEliminationVarianceStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == BatchedEliminationVarianceStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == BatchedEliminationVarianceStatus.IN_PROGRESS || next == BatchedEliminationVarianceStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == BatchedEliminationVarianceStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedEliminationVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched elimination variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "batched elimination variance", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double projectedTotal() {
        return Math.round((budget + exposure) * 100.0) / 100.0;
    }

    public BatchedEliminationVariance copy() {
        return new BatchedEliminationVariance(code, name, approvalLimit, exposure, budget, tags, approved, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
