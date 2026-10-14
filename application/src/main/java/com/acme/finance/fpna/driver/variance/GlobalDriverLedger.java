package com.acme.finance.fpna.driver.variance;

import com.acme.finance.kit.text.Text;

/** The record of a global driver ledger and its current status. */
public final class GlobalDriverLedger {
    private String code;
    private String title;
    private String channel;
    private String fiscalPeriod;
    private final double amount;
    private double floorValue;
    private GlobalDriverLedgerStatus status;

    public GlobalDriverLedger(
            String code,
            String title,
            String channel,
            String fiscalPeriod,
            double amount,
            double floorValue,
            GlobalDriverLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.channel = channel;
        this.fiscalPeriod = fiscalPeriod;
        this.amount = amount;
        this.floorValue = floorValue;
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

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getAmount() {
        return amount;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public GlobalDriverLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalDriverLedgerStatus status) {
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

    public boolean canMoveTo(GlobalDriverLedgerStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == GlobalDriverLedgerStatus.REJECTED || next == GlobalDriverLedgerStatus.WITHDRAWN;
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

    public void moveTo(GlobalDriverLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global driver ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netLoad() {
        return Math.round((amount - floorValue) * 100.0) / 100.0;
    }

    public GlobalDriverLedger copy() {
        return new GlobalDriverLedger(code, title, channel, fiscalPeriod, amount, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
