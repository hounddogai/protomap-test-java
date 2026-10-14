package com.acme.finance.credit.creditline.target;

import com.acme.finance.kit.text.Text;

/** The record of a rolling credit line batch and its current status. */
public final class RollingCreditLineBatch {
    private final String code;
    private String label;
    private final boolean archived;
    private double score;
    private final double principal;
    private final String segment;
    private final String name;
    private final String description;
    private RollingCreditLineBatchStatus status;

    public RollingCreditLineBatch(
            String code,
            String label,
            boolean archived,
            double score,
            double principal,
            String segment,
            String name,
            String description,
            RollingCreditLineBatchStatus status) {
        this.code = code;
        this.label = label;
        this.archived = archived;
        this.score = score;
        this.principal = principal;
        this.segment = segment;
        this.name = name;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getSegment() {
        return segment;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public RollingCreditLineBatchStatus getStatus() {
        return status;
    }

    public void setStatus(RollingCreditLineBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingCreditLineBatchStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RollingCreditLineBatchStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingCreditLineBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling credit line batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netTotal() {
        return Math.round((score - principal) * 100.0) / 100.0;
    }

    public RollingCreditLineBatch copy() {
        return new RollingCreditLineBatch(code, label, archived, score, principal, segment, name, description, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
