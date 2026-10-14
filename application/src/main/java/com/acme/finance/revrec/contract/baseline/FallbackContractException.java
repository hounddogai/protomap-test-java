package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.text.Text;

/** The record of a fallback contract exception and its current status. */
public final class FallbackContractException {
    private String code;
    private final String title;
    private final String region;
    private final double threshold;
    private String unit;
    private final String ledgerCode;
    private int retries;
    private final double rate;
    private final String channel;
    private final String counterparty;
    private FallbackContractExceptionStatus status;

    public FallbackContractException(
            String code,
            String title,
            String region,
            double threshold,
            String unit,
            String ledgerCode,
            int retries,
            double rate,
            String channel,
            String counterparty,
            FallbackContractExceptionStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.threshold = threshold;
        this.unit = unit;
        this.ledgerCode = ledgerCode;
        this.retries = retries;
        this.rate = rate;
        this.channel = channel;
        this.counterparty = counterparty;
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

    public String getRegion() {
        return region;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public double getRate() {
        return rate;
    }

    public String getChannel() {
        return channel;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public FallbackContractExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackContractExceptionStatus status) {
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

    public boolean canMoveTo(FallbackContractExceptionStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FallbackContractExceptionStatus.APPROVED;
            }
            case APPROVED -> {
                return next == FallbackContractExceptionStatus.REJECTED || next == FallbackContractExceptionStatus.WITHDRAWN;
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

    public void moveTo(FallbackContractExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback contract exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netLoad() {
        return Math.round((rate - threshold) * 100.0) / 100.0;
    }

    public FallbackContractException copy() {
        return new FallbackContractException(
                code,
                title,
                region,
                threshold,
                unit,
                ledgerCode,
                retries,
                rate,
                channel,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
