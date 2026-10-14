package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.text.Text;

/** The record of a deferral tier and its current status. */
public final class DeferralTier {
    private String code;
    private String title;
    private String glAccount;
    private double amount;
    private int sequence;
    private final String channel;
    private DeferralTierStatus status;

    public DeferralTier(
            String code,
            String title,
            String glAccount,
            double amount,
            int sequence,
            String channel,
            DeferralTierStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.amount = amount;
        this.sequence = sequence;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getChannel() {
        return channel;
    }

    public DeferralTierStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralTierStatus status) {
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

    public boolean canMoveTo(DeferralTierStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == DeferralTierStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DeferralTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedVolume() {
        return Math.round((amount - (double) sequence) * 100.0) / 100.0;
    }

    public DeferralTier copy() {
        return new DeferralTier(code, title, glAccount, amount, sequence, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
