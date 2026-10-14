package com.acme.finance.revrec.standaloneprice.preference;

import com.acme.finance.kit.text.Text;

/** One standalone price preference, with what the planners need to act on it. */
public final class StandalonePricePreference {
    private String code;
    private String name;
    private String counterparty;
    private final double taxRate;
    private String segment;
    private int revision;
    private final double principal;
    private final double discount;
    private final String channel;
    private StandalonePricePreferenceStatus status;

    public StandalonePricePreference(
            String code,
            String name,
            String counterparty,
            double taxRate,
            String segment,
            int revision,
            double principal,
            double discount,
            String channel,
            StandalonePricePreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.counterparty = counterparty;
        this.taxRate = taxRate;
        this.segment = segment;
        this.revision = revision;
        this.principal = principal;
        this.discount = discount;
        this.channel = channel;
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

    public void setName(String name) {
        this.name = name;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getDiscount() {
        return discount;
    }

    public String getChannel() {
        return channel;
    }

    public StandalonePricePreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePricePreferenceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StandalonePricePreferenceStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == StandalonePricePreferenceStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == StandalonePricePreferenceStatus.COMPLETED || next == StandalonePricePreferenceStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == StandalonePricePreferenceStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(StandalonePricePreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedLoad() {
        return Math.round((principal - (double) revision) * 100.0) / 100.0;
    }

    public StandalonePricePreference copy() {
        return new StandalonePricePreference(
                code,
                name,
                counterparty,
                taxRate,
                segment,
                revision,
                principal,
                discount,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
