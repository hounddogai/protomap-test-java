package com.acme.finance.taxops.taxlot.tier;

import com.acme.finance.kit.text.Text;

/** A tax lot tier. Its code is unique within a tenant. */
public final class TaxLotTier {
    private String code;
    private String title;
    private final double rate;
    private String channel;
    private String segment;
    private TaxLotTierStatus status;

    public TaxLotTier(String code, String title, double rate, String channel, String segment, TaxLotTierStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.channel = channel;
        this.segment = segment;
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

    public double getRate() {
        return rate;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public TaxLotTierStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotTierStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxLotTierStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == TaxLotTierStatus.REVOKED || next == TaxLotTierStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxLotTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tax lot tier", code);
    }

    public double measuredValue() {
        return rate;
    }

    public TaxLotTier copy() {
        return new TaxLotTier(code, title, rate, channel, segment, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
