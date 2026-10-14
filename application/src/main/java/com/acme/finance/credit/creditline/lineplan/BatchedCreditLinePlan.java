package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.text.Text;

/** A batched credit line plan. Its code is unique within a tenant. */
public final class BatchedCreditLinePlan {
    private final String code;
    private final String title;
    private final double score;
    private final String summary;
    private final double exposure;
    private final double ratio;
    private BatchedCreditLinePlanStatus status;

    public BatchedCreditLinePlan(
            String code,
            String title,
            double score,
            String summary,
            double exposure,
            double ratio,
            BatchedCreditLinePlanStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.summary = summary;
        this.exposure = exposure;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getScore() {
        return score;
    }

    public String getSummary() {
        return summary;
    }

    public double getExposure() {
        return exposure;
    }

    public double getRatio() {
        return ratio;
    }

    public BatchedCreditLinePlanStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedCreditLinePlanStatus status) {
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

    public boolean canMoveTo(BatchedCreditLinePlanStatus next) {
        switch (status) {
            case OPEN -> {
                return next == BatchedCreditLinePlanStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedCreditLinePlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched credit line plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedValue() {
        return Math.round((exposure - ratio) * 100.0) / 100.0;
    }

    public BatchedCreditLinePlan copy() {
        return new BatchedCreditLinePlan(code, title, score, summary, exposure, ratio, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
