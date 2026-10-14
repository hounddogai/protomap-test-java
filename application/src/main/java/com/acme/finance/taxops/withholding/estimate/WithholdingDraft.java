package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.kit.text.Text;

/** One withholding draft, with what the planners need to act on it. */
public final class WithholdingDraft {
    private String code;
    private final String title;
    private final double fxRate;
    private final String glAccount;
    private String checksum;
    private final String counterparty;
    private final boolean approved;
    private final String channel;
    private WithholdingDraftStatus status;

    public WithholdingDraft(
            String code,
            String title,
            double fxRate,
            String glAccount,
            String checksum,
            String counterparty,
            boolean approved,
            String channel,
            WithholdingDraftStatus status) {
        this.code = code;
        this.title = title;
        this.fxRate = fxRate;
        this.glAccount = glAccount;
        this.checksum = checksum;
        this.counterparty = counterparty;
        this.approved = approved;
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

    public double getFxRate() {
        return fxRate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getChannel() {
        return channel;
    }

    public WithholdingDraftStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingDraftStatus status) {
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

    public boolean canMoveTo(WithholdingDraftStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == WithholdingDraftStatus.WITHDRAWN;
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

    public void moveTo(WithholdingDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "withholding draft", code);
    }

    public double measuredValue() {
        return fxRate;
    }

    public WithholdingDraft copy() {
        return new WithholdingDraft(code, title, fxRate, glAccount, checksum, counterparty, approved, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
