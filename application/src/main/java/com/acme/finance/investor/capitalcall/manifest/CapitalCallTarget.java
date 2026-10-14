package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.text.Text;

/** The record of a capital call target and its current status. */
public final class CapitalCallTarget {
    private String code;
    private final String name;
    private double score;
    private String currency;
    private final String checksum;
    private final double weight;
    private int limit;
    private final String segment;
    private final double exposure;
    private int startsAt;
    private final String counterparty;
    private CapitalCallTargetStatus status;

    public CapitalCallTarget(
            String code,
            String name,
            double score,
            String currency,
            String checksum,
            double weight,
            int limit,
            String segment,
            double exposure,
            int startsAt,
            String counterparty,
            CapitalCallTargetStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.currency = currency;
        this.checksum = checksum;
        this.weight = weight;
        this.limit = limit;
        this.segment = segment;
        this.exposure = exposure;
        this.startsAt = startsAt;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getWeight() {
        return weight;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getSegment() {
        return segment;
    }

    public double getExposure() {
        return exposure;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public CapitalCallTargetStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallTargetStatus status) {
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

    public boolean canMoveTo(CapitalCallTargetStatus next) {
        switch (status) {
            case NEW -> {
                return next == CapitalCallTargetStatus.QUEUED || next == CapitalCallTargetStatus.RUNNING;
            }
            case QUEUED -> {
                return next == CapitalCallTargetStatus.RUNNING || next == CapitalCallTargetStatus.DONE;
            }
            case RUNNING -> {
                return next == CapitalCallTargetStatus.DONE || next == CapitalCallTargetStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "capital call target", code);
    }

    public double projectedExposure() {
        return Math.round((double) limit * weight * 100.0) / 100.0;
    }

    public CapitalCallTarget copy() {
        return new CapitalCallTarget(
                code,
                name,
                score,
                currency,
                checksum,
                weight,
                limit,
                segment,
                exposure,
                startsAt,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
