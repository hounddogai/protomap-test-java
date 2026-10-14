package com.acme.finance.credit.creditline.plan;

import com.acme.finance.kit.text.Text;

/** A credit line plan. Its code is unique within a tenant. */
public final class CreditLinePlan {
    private final String code;
    private final String title;
    private String label;
    private String description;
    private final boolean visible;
    private final double score;
    private CreditLinePlanStatus status;

    public CreditLinePlan(
            String code,
            String title,
            String label,
            String description,
            boolean visible,
            double score,
            CreditLinePlanStatus status) {
        this.code = code;
        this.title = title;
        this.label = label;
        this.description = description;
        this.visible = visible;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getScore() {
        return score;
    }

    public CreditLinePlanStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLinePlanStatus status) {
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

    public boolean canMoveTo(CreditLinePlanStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == CreditLinePlanStatus.SUSPENDED || next == CreditLinePlanStatus.CLOSED;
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

    public void moveTo(CreditLinePlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return score;
    }

    public CreditLinePlan copy() {
        return new CreditLinePlan(code, title, label, description, visible, score, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
