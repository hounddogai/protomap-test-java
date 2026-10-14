package com.acme.finance.regreport.submission.exception;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive submission window and its current status. */
public final class AdaptiveSubmissionWindow {
    private final String code;
    private final String name;
    private final String invoiceRef;
    private final double score;
    private final double margin;
    private String reviewer;
    private final String ledgerCode;
    private final int quantity;
    private final double exposure;
    private final double cost;
    private final boolean visible;
    private AdaptiveSubmissionWindowStatus status;

    public AdaptiveSubmissionWindow(
            String code,
            String name,
            String invoiceRef,
            double score,
            double margin,
            String reviewer,
            String ledgerCode,
            int quantity,
            double exposure,
            double cost,
            boolean visible,
            AdaptiveSubmissionWindowStatus status) {
        this.code = code;
        this.name = name;
        this.invoiceRef = invoiceRef;
        this.score = score;
        this.margin = margin;
        this.reviewer = reviewer;
        this.ledgerCode = ledgerCode;
        this.quantity = quantity;
        this.exposure = exposure;
        this.cost = cost;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getScore() {
        return score;
    }

    public double getMargin() {
        return margin;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getExposure() {
        return exposure;
    }

    public double getCost() {
        return cost;
    }

    public boolean isVisible() {
        return visible;
    }

    public AdaptiveSubmissionWindowStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveSubmissionWindowStatus status) {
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

    public boolean canMoveTo(AdaptiveSubmissionWindowStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == AdaptiveSubmissionWindowStatus.PENDING || next == AdaptiveSubmissionWindowStatus.CLOSED;
            }
            case PENDING -> {
                return next == AdaptiveSubmissionWindowStatus.ACTIVE || next == AdaptiveSubmissionWindowStatus.SUSPENDED;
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
                return next == AdaptiveSubmissionWindowStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveSubmissionWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive submission window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double weightedExposure() {
        return Math.round((margin + score) * 100.0) / 100.0;
    }

    public AdaptiveSubmissionWindow copy() {
        return new AdaptiveSubmissionWindow(
                code,
                name,
                invoiceRef,
                score,
                margin,
                reviewer,
                ledgerCode,
                quantity,
                exposure,
                cost,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
