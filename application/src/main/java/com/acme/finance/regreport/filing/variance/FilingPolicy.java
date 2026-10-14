package com.acme.finance.regreport.filing.variance;

import com.acme.finance.kit.text.Text;

/** The record of a filing policy and its current status. */
public final class FilingPolicy {
    private final String code;
    private final String title;
    private double maximum;
    private final double ceiling;
    private final int windowDays;
    private String counterparty;
    private final String reviewer;
    private final double discount;
    private final String glAccount;
    private final String notes;
    private int createdAt;
    private FilingPolicyStatus status;

    public FilingPolicy(
            String code,
            String title,
            double maximum,
            double ceiling,
            int windowDays,
            String counterparty,
            String reviewer,
            double discount,
            String glAccount,
            String notes,
            int createdAt,
            FilingPolicyStatus status) {
        this.code = code;
        this.title = title;
        this.maximum = maximum;
        this.ceiling = ceiling;
        this.windowDays = windowDays;
        this.counterparty = counterparty;
        this.reviewer = reviewer;
        this.discount = discount;
        this.glAccount = glAccount;
        this.notes = notes;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getDiscount() {
        return discount;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getNotes() {
        return notes;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public FilingPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(FilingPolicyStatus status) {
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

    public boolean canMoveTo(FilingPolicyStatus next) {
        switch (status) {
            case CREATED -> {
                return next == FilingPolicyStatus.PUBLISHED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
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

    public void moveTo(FilingPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "filing policy", code);
    }

    public double netVolume() {
        return Math.round(ceiling * (double) windowDays * 100.0) / 100.0;
    }

    public FilingPolicy copy() {
        return new FilingPolicy(
                code,
                title,
                maximum,
                ceiling,
                windowDays,
                counterparty,
                reviewer,
                discount,
                glAccount,
                notes,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
