package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.text.Text;

/** A tax return budget. Its code is unique within a tenant. */
public final class TaxReturnBudget {
    private String code;
    private String title;
    private final boolean visible;
    private int createdAt;
    private final double weight;
    private final String costCenter;
    private double score;
    private String entityCode;
    private final String category;
    private TaxReturnBudgetStatus status;

    public TaxReturnBudget(
            String code,
            String title,
            boolean visible,
            int createdAt,
            double weight,
            String costCenter,
            double score,
            String entityCode,
            String category,
            TaxReturnBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.createdAt = createdAt;
        this.weight = weight;
        this.costCenter = costCenter;
        this.score = score;
        this.entityCode = entityCode;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getWeight() {
        return weight;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getCategory() {
        return category;
    }

    public TaxReturnBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnBudgetStatus status) {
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

    public boolean canMoveTo(TaxReturnBudgetStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(TaxReturnBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "tax return budget", code);
    }

    public double netValue() {
        return Math.round(score * (double) createdAt * 100.0) / 100.0;
    }

    public TaxReturnBudget copy() {
        return new TaxReturnBudget(
                code,
                title,
                visible,
                createdAt,
                weight,
                costCenter,
                score,
                entityCode,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
