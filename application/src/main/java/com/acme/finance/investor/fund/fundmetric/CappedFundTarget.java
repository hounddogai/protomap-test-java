package com.acme.finance.investor.fund.fundmetric;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One capped fund target, with what the planners need to act on it. */
public final class CappedFundTarget {
    private final String code;
    private final String title;
    private final double score;
    private int revision;
    private final double amount;
    private final int priority;
    private final int capacity;
    private final double margin;
    private String channel;
    private final String counterparty;
    private final Map<String, String> attributes;
    private CappedFundTargetStatus status;

    public CappedFundTarget(
            String code,
            String title,
            double score,
            int revision,
            double amount,
            int priority,
            int capacity,
            double margin,
            String channel,
            String counterparty,
            Map<String, String> attributes,
            CappedFundTargetStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.revision = revision;
        this.amount = amount;
        this.priority = priority;
        this.capacity = capacity;
        this.margin = margin;
        this.channel = channel;
        this.counterparty = counterparty;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getScore() {
        return score;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getAmount() {
        return amount;
    }

    public int getPriority() {
        return priority;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getMargin() {
        return margin;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public CappedFundTargetStatus getStatus() {
        return status;
    }

    public void setStatus(CappedFundTargetStatus status) {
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

    public boolean canMoveTo(CappedFundTargetStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == CappedFundTargetStatus.ACTIVE;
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
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedFundTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped fund target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "capped fund target", code);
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

    public double effectiveTotal() {
        return Math.round(((double) capacity - (double) revision) * 100.0) / 100.0;
    }

    public CappedFundTarget copy() {
        return new CappedFundTarget(
                code,
                title,
                score,
                revision,
                amount,
                priority,
                capacity,
                margin,
                channel,
                counterparty,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
