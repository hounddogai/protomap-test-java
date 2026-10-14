package com.acme.finance.revrec.contract.ledger;

import com.acme.finance.kit.text.Text;

/** One contract ledger, with what the planners need to act on it. */
public final class ContractLedger {
    private final String code;
    private final String title;
    private final int graceDays;
    private final String glAccount;
    private int endsAt;
    private final double fxRate;
    private String checksum;
    private final double principal;
    private final String channel;
    private ContractLedgerStatus status;

    public ContractLedger(
            String code,
            String title,
            int graceDays,
            String glAccount,
            int endsAt,
            double fxRate,
            String checksum,
            double principal,
            String channel,
            ContractLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.glAccount = glAccount;
        this.endsAt = endsAt;
        this.fxRate = fxRate;
        this.checksum = checksum;
        this.principal = principal;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getChannel() {
        return channel;
    }

    public ContractLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(ContractLedgerStatus status) {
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

    public boolean canMoveTo(ContractLedgerStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ContractLedgerStatus.SCHEDULED || next == ContractLedgerStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ContractLedgerStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ContractLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedVolume() {
        return Math.round(((double) graceDays - principal) * 100.0) / 100.0;
    }

    public ContractLedger copy() {
        return new ContractLedger(
                code,
                title,
                graceDays,
                glAccount,
                endsAt,
                fxRate,
                checksum,
                principal,
                channel,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
