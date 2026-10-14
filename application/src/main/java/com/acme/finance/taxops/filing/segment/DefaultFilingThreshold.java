package com.acme.finance.taxops.filing.segment;

import com.acme.finance.kit.text.Text;

/** A default filing threshold. Its code is unique within a tenant. */
public final class DefaultFilingThreshold {
    private final String code;
    private final String title;
    private final int sequence;
    private final double interestRate;
    private final String counterparty;
    private final double principal;
    private final String region;
    private final String reviewer;
    private final String category;
    private int createdAt;
    private final int startsAt;
    private DefaultFilingThresholdStatus status;

    public DefaultFilingThreshold(
            String code,
            String title,
            int sequence,
            double interestRate,
            String counterparty,
            double principal,
            String region,
            String reviewer,
            String category,
            int createdAt,
            int startsAt,
            DefaultFilingThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.sequence = sequence;
        this.interestRate = interestRate;
        this.counterparty = counterparty;
        this.principal = principal;
        this.region = region;
        this.reviewer = reviewer;
        this.category = category;
        this.createdAt = createdAt;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getSequence() {
        return sequence;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getRegion() {
        return region;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getCategory() {
        return category;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public DefaultFilingThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultFilingThresholdStatus status) {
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

    public boolean canMoveTo(DefaultFilingThresholdStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == DefaultFilingThresholdStatus.APPROVED || next == DefaultFilingThresholdStatus.REJECTED;
            }
            case APPROVED -> {
                return next == DefaultFilingThresholdStatus.REJECTED || next == DefaultFilingThresholdStatus.WITHDRAWN;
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

    public void moveTo(DefaultFilingThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default filing threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveVolume() {
        return Math.round((interestRate + principal) * 100.0) / 100.0;
    }

    public DefaultFilingThreshold copy() {
        return new DefaultFilingThreshold(
                code,
                title,
                sequence,
                interestRate,
                counterparty,
                principal,
                region,
                reviewer,
                category,
                createdAt,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
