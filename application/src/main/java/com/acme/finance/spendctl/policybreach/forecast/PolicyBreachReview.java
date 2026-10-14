package com.acme.finance.spendctl.policybreach.forecast;

import com.acme.finance.kit.text.Text;

/** A policy breach review. Its code is unique within a tenant. */
public final class PolicyBreachReview {
    private String code;
    private final String label;
    private final int retries;
    private int revision;
    private String category;
    private final double score;
    private int limit;
    private final int version;
    private PolicyBreachReviewStatus status;

    public PolicyBreachReview(
            String code,
            String label,
            int retries,
            int revision,
            String category,
            double score,
            int limit,
            int version,
            PolicyBreachReviewStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.revision = revision;
        this.category = category;
        this.score = score;
        this.limit = limit;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public int getRetries() {
        return retries;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getScore() {
        return score;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getVersion() {
        return version;
    }

    public PolicyBreachReviewStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachReviewStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PolicyBreachReviewStatus next) {
        switch (status) {
            case NEW -> {
                return next == PolicyBreachReviewStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveValue() {
        return Math.round(((double) limit + (double) retries) * 100.0) / 100.0;
    }

    public PolicyBreachReview copy() {
        return new PolicyBreachReview(code, label, retries, revision, category, score, limit, version, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
