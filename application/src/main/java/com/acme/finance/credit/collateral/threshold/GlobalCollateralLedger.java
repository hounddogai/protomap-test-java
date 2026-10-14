package com.acme.finance.credit.collateral.threshold;

import com.acme.finance.kit.text.Text;

/** One global collateral ledger, with what the planners need to act on it. */
public final class GlobalCollateralLedger {
    private String code;
    private final String name;
    private int startsAt;
    private final boolean archived;
    private final String ledgerCode;
    private String channel;
    private final int limit;
    private final String country;
    private final double minimum;
    private final int windowDays;
    private GlobalCollateralLedgerStatus status;

    public GlobalCollateralLedger(
            String code,
            String name,
            int startsAt,
            boolean archived,
            String ledgerCode,
            String channel,
            int limit,
            String country,
            double minimum,
            int windowDays,
            GlobalCollateralLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.startsAt = startsAt;
        this.archived = archived;
        this.ledgerCode = ledgerCode;
        this.channel = channel;
        this.limit = limit;
        this.country = country;
        this.minimum = minimum;
        this.windowDays = windowDays;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getLimit() {
        return limit;
    }

    public String getCountry() {
        return country;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public GlobalCollateralLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalCollateralLedgerStatus status) {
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

    public boolean canMoveTo(GlobalCollateralLedgerStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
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

    public void moveTo(GlobalCollateralLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global collateral ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedLoad() {
        return Math.round(((double) windowDays - (double) startsAt) * 100.0) / 100.0;
    }

    public GlobalCollateralLedger copy() {
        return new GlobalCollateralLedger(
                code,
                name,
                startsAt,
                archived,
                ledgerCode,
                channel,
                limit,
                country,
                minimum,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
