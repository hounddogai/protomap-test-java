package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.text.Text;

/** The record of a pending contract score and its current status. */
public final class PendingContractScore {
    private final String code;
    private final String title;
    private final String invoiceRef;
    private final String counterparty;
    private final int priority;
    private int updatedAt;
    private final int windowDays;
    private final String notes;
    private final double budget;
    private final double ratio;
    private PendingContractScoreStatus status;

    public PendingContractScore(
            String code,
            String title,
            String invoiceRef,
            String counterparty,
            int priority,
            int updatedAt,
            int windowDays,
            String notes,
            double budget,
            double ratio,
            PendingContractScoreStatus status) {
        this.code = code;
        this.title = title;
        this.invoiceRef = invoiceRef;
        this.counterparty = counterparty;
        this.priority = priority;
        this.updatedAt = updatedAt;
        this.windowDays = windowDays;
        this.notes = notes;
        this.budget = budget;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getPriority() {
        return priority;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getNotes() {
        return notes;
    }

    public double getBudget() {
        return budget;
    }

    public double getRatio() {
        return ratio;
    }

    public PendingContractScoreStatus getStatus() {
        return status;
    }

    public void setStatus(PendingContractScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingContractScoreStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PendingContractScoreStatus.READY;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == PendingContractScoreStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingContractScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending contract score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netTotal() {
        return Math.round((double) priority * (double) windowDays * 100.0) / 100.0;
    }

    public PendingContractScore copy() {
        return new PendingContractScore(
                code,
                title,
                invoiceRef,
                counterparty,
                priority,
                updatedAt,
                windowDays,
                notes,
                budget,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
