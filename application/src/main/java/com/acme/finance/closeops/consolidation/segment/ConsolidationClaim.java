package com.acme.finance.closeops.consolidation.segment;

import com.acme.finance.kit.text.Text;

/** The record of a consolidation claim and its current status. */
public final class ConsolidationClaim {
    private final String code;
    private String title;
    private double discount;
    private int valueDate;
    private final int retries;
    private String channel;
    private String label;
    private final String locale;
    private final int attempts;
    private final int capacity;
    private final String checksum;
    private ConsolidationClaimStatus status;

    public ConsolidationClaim(
            String code,
            String title,
            double discount,
            int valueDate,
            int retries,
            String channel,
            String label,
            String locale,
            int attempts,
            int capacity,
            String checksum,
            ConsolidationClaimStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.valueDate = valueDate;
        this.retries = retries;
        this.channel = channel;
        this.label = label;
        this.locale = locale;
        this.attempts = attempts;
        this.capacity = capacity;
        this.checksum = checksum;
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

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getRetries() {
        return retries;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getLocale() {
        return locale;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getChecksum() {
        return checksum;
    }

    public ConsolidationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationClaimStatus status) {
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

    public boolean canMoveTo(ConsolidationClaimStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ConsolidationClaimStatus.ACTIVE;
            }
            case PENDING -> {
                return next == ConsolidationClaimStatus.ACTIVE || next == ConsolidationClaimStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == ConsolidationClaimStatus.SUSPENDED || next == ConsolidationClaimStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == ConsolidationClaimStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedLoad() {
        return Math.round((discount + (double) valueDate) * 100.0) / 100.0;
    }

    public ConsolidationClaim copy() {
        return new ConsolidationClaim(
                code,
                title,
                discount,
                valueDate,
                retries,
                channel,
                label,
                locale,
                attempts,
                capacity,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
