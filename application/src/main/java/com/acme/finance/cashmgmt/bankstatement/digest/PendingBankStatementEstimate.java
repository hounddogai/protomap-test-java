package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.text.Text;

/** A pending bank statement estimate. Its code is unique within a tenant. */
public final class PendingBankStatementEstimate {
    private String code;
    private String name;
    private int tenorDays;
    private final String channel;
    private final String notes;
    private final int windowDays;
    private PendingBankStatementEstimateStatus status;

    public PendingBankStatementEstimate(
            String code,
            String name,
            int tenorDays,
            String channel,
            String notes,
            int windowDays,
            PendingBankStatementEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.channel = channel;
        this.notes = notes;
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

    public void setName(String name) {
        this.name = name;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getChannel() {
        return channel;
    }

    public String getNotes() {
        return notes;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public PendingBankStatementEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(PendingBankStatementEstimateStatus status) {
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

    public boolean canMoveTo(PendingBankStatementEstimateStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PendingBankStatementEstimateStatus.REVOKED;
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

    public void moveTo(PendingBankStatementEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending bank statement estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedTotal() {
        return Math.round((double) windowDays * (double) tenorDays * 100.0) / 100.0;
    }

    public PendingBankStatementEstimate copy() {
        return new PendingBankStatementEstimate(code, name, tenorDays, channel, notes, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
