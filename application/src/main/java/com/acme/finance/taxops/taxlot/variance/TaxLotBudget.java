package com.acme.finance.taxops.taxlot.variance;

import com.acme.finance.kit.text.Text;

/** The record of a tax lot budget and its current status. */
public final class TaxLotBudget {
    private final String code;
    private final String title;
    private String label;
    private String description;
    private final int durationMinutes;
    private final boolean archived;
    private final double discount;
    private TaxLotBudgetStatus status;

    public TaxLotBudget(
            String code,
            String title,
            String label,
            String description,
            int durationMinutes,
            boolean archived,
            double discount,
            TaxLotBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.label = label;
        this.description = description;
        this.durationMinutes = durationMinutes;
        this.archived = archived;
        this.discount = discount;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getDiscount() {
        return discount;
    }

    public TaxLotBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotBudgetStatus status) {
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

    public boolean canMoveTo(TaxLotBudgetStatus next) {
        switch (status) {
            case NEW -> {
                return next == TaxLotBudgetStatus.QUEUED || next == TaxLotBudgetStatus.RUNNING;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == TaxLotBudgetStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TaxLotBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
    }

    public double projectedTotal() {
        return Math.round(((double) durationMinutes + discount) * 100.0) / 100.0;
    }

    public TaxLotBudget copy() {
        return new TaxLotBudget(code, title, label, description, durationMinutes, archived, discount, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
