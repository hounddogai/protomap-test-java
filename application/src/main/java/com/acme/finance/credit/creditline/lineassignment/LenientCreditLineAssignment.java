package com.acme.finance.credit.creditline.lineassignment;

import com.acme.finance.kit.text.Text;

/** A lenient credit line assignment as the credit line team keeps it. */
public final class LenientCreditLineAssignment {
    private String code;
    private String title;
    private final String counterparty;
    private String reviewer;
    private final int graceDays;
    private final int valueDate;
    private final String description;
    private final boolean visible;
    private double score;
    private final double amount;
    private LenientCreditLineAssignmentStatus status;

    public LenientCreditLineAssignment(
            String code,
            String title,
            String counterparty,
            String reviewer,
            int graceDays,
            int valueDate,
            String description,
            boolean visible,
            double score,
            double amount,
            LenientCreditLineAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.counterparty = counterparty;
        this.reviewer = reviewer;
        this.graceDays = graceDays;
        this.valueDate = valueDate;
        this.description = description;
        this.visible = visible;
        this.score = score;
        this.amount = amount;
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

    public String getCounterparty() {
        return counterparty;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getDescription() {
        return description;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getAmount() {
        return amount;
    }

    public LenientCreditLineAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(LenientCreditLineAssignmentStatus status) {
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

    public boolean canMoveTo(LenientCreditLineAssignmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientCreditLineAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient credit line assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedVolume() {
        return Math.round((score - (double) valueDate) * 100.0) / 100.0;
    }

    public LenientCreditLineAssignment copy() {
        return new LenientCreditLineAssignment(
                code,
                title,
                counterparty,
                reviewer,
                graceDays,
                valueDate,
                description,
                visible,
                score,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
