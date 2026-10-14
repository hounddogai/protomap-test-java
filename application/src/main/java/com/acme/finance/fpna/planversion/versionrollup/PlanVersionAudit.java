package com.acme.finance.fpna.planversion.versionrollup;

import com.acme.finance.kit.text.Text;

/** A plan version audit. Its code is unique within a tenant. */
public final class PlanVersionAudit {
    private final String code;
    private String title;
    private final String currency;
    private final double score;
    private final double amount;
    private double margin;
    private String notes;
    private final double exposure;
    private final double maximum;
    private final String timezone;
    private PlanVersionAuditStatus status;

    public PlanVersionAudit(
            String code,
            String title,
            String currency,
            double score,
            double amount,
            double margin,
            String notes,
            double exposure,
            double maximum,
            String timezone,
            PlanVersionAuditStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.score = score;
        this.amount = amount;
        this.margin = margin;
        this.notes = notes;
        this.exposure = exposure;
        this.maximum = maximum;
        this.timezone = timezone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCurrency() {
        return currency;
    }

    public double getScore() {
        return score;
    }

    public double getAmount() {
        return amount;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getExposure() {
        return exposure;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getTimezone() {
        return timezone;
    }

    public PlanVersionAuditStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionAuditStatus status) {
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

    public boolean canMoveTo(PlanVersionAuditStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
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

    public void moveTo(PlanVersionAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "plan version audit", code);
    }

    public double weightedLoad() {
        return Math.round((maximum + amount) * 100.0) / 100.0;
    }

    public PlanVersionAudit copy() {
        return new PlanVersionAudit(
                code,
                title,
                currency,
                score,
                amount,
                margin,
                notes,
                exposure,
                maximum,
                timezone,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
