package com.acme.finance.cashmgmt.pool.score;

import com.acme.finance.kit.text.Text;

/** The record of a manual pool score and its current status. */
public final class ManualPoolScore {
    private final String code;
    private String title;
    private String ledgerCode;
    private final int capacity;
    private final double floorValue;
    private final String country;
    private final String glAccount;
    private final boolean archived;
    private final double exposure;
    private double approvalLimit;
    private final double budget;
    private ManualPoolScoreStatus status;

    public ManualPoolScore(
            String code,
            String title,
            String ledgerCode,
            int capacity,
            double floorValue,
            String country,
            String glAccount,
            boolean archived,
            double exposure,
            double approvalLimit,
            double budget,
            ManualPoolScoreStatus status) {
        this.code = code;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.capacity = capacity;
        this.floorValue = floorValue;
        this.country = country;
        this.glAccount = glAccount;
        this.archived = archived;
        this.exposure = exposure;
        this.approvalLimit = approvalLimit;
        this.budget = budget;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getCountry() {
        return country;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getExposure() {
        return exposure;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public double getBudget() {
        return budget;
    }

    public ManualPoolScoreStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPoolScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualPoolScoreStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ManualPoolScoreStatus.APPROVED || next == ManualPoolScoreStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualPoolScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual pool score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual pool score", code);
    }

    public double effectiveTotal() {
        return Math.round((budget + (double) capacity) * 100.0) / 100.0;
    }

    public ManualPoolScore copy() {
        return new ManualPoolScore(
                code,
                title,
                ledgerCode,
                capacity,
                floorValue,
                country,
                glAccount,
                archived,
                exposure,
                approvalLimit,
                budget,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
