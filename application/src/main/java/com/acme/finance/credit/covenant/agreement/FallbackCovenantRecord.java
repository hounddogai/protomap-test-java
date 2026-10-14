package com.acme.finance.credit.covenant.agreement;

import com.acme.finance.kit.text.Text;

/** A fallback covenant record as the covenant team keeps it. */
public final class FallbackCovenantRecord {
    private String code;
    private final String title;
    private double cost;
    private final double ceiling;
    private final int graceDays;
    private double weight;
    private String channel;
    private FallbackCovenantRecordStatus status;

    public FallbackCovenantRecord(
            String code,
            String title,
            double cost,
            double ceiling,
            int graceDays,
            double weight,
            String channel,
            FallbackCovenantRecordStatus status) {
        this.code = code;
        this.title = title;
        this.cost = cost;
        this.ceiling = ceiling;
        this.graceDays = graceDays;
        this.weight = weight;
        this.channel = channel;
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

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public FallbackCovenantRecordStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackCovenantRecordStatus status) {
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

    public boolean canMoveTo(FallbackCovenantRecordStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == FallbackCovenantRecordStatus.SUSPENDED || next == FallbackCovenantRecordStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == FallbackCovenantRecordStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(FallbackCovenantRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback covenant record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedTotal() {
        return Math.round((weight + cost) * 100.0) / 100.0;
    }

    public FallbackCovenantRecord copy() {
        return new FallbackCovenantRecord(code, title, cost, ceiling, graceDays, weight, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
