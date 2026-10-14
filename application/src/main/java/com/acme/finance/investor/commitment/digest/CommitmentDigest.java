package com.acme.finance.investor.commitment.digest;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a commitment digest and its current status. */
public final class CommitmentDigest {
    private String code;
    private String title;
    private int startsAt;
    private final int priority;
    private final double rate;
    private int windowDays;
    private final double interestRate;
    private final Map<String, String> attributes;
    private final double cost;
    private final double minimum;
    private final double taxRate;
    private CommitmentDigestStatus status;

    public CommitmentDigest(
            String code,
            String title,
            int startsAt,
            int priority,
            double rate,
            int windowDays,
            double interestRate,
            Map<String, String> attributes,
            double cost,
            double minimum,
            double taxRate,
            CommitmentDigestStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.priority = priority;
        this.rate = rate;
        this.windowDays = windowDays;
        this.interestRate = interestRate;
        this.attributes = attributes;
        this.cost = cost;
        this.minimum = minimum;
        this.taxRate = taxRate;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getPriority() {
        return priority;
    }

    public double getRate() {
        return rate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getCost() {
        return cost;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public CommitmentDigestStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentDigestStatus status) {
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

    public boolean canMoveTo(CommitmentDigestStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == CommitmentDigestStatus.ACTIVE || next == CommitmentDigestStatus.SUSPENDED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == CommitmentDigestStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double adjustedVolume() {
        return Math.round(((double) windowDays + (double) priority) * 100.0) / 100.0;
    }

    public CommitmentDigest copy() {
        return new CommitmentDigest(
                code,
                title,
                startsAt,
                priority,
                rate,
                windowDays,
                interestRate,
                attributes,
                cost,
                minimum,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
