package com.acme.finance.leasing.renewal.window;

import com.acme.finance.kit.text.Text;

/** One renewal proposal, with what the planners need to act on it. */
public final class RenewalProposal {
    private String code;
    private String label;
    private final int capacity;
    private final double margin;
    private final String currency;
    private final String glAccount;
    private int expiresAt;
    private double discount;
    private final int graceDays;
    private RenewalProposalStatus status;

    public RenewalProposal(
            String code,
            String label,
            int capacity,
            double margin,
            String currency,
            String glAccount,
            int expiresAt,
            double discount,
            int graceDays,
            RenewalProposalStatus status) {
        this.code = code;
        this.label = label;
        this.capacity = capacity;
        this.margin = margin;
        this.currency = currency;
        this.glAccount = glAccount;
        this.expiresAt = expiresAt;
        this.discount = discount;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getMargin() {
        return margin;
    }

    public String getCurrency() {
        return currency;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public RenewalProposalStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalProposalStatus status) {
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

    public boolean canMoveTo(RenewalProposalStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == RenewalProposalStatus.GRANTED || next == RenewalProposalStatus.REVOKED;
            }
            case GRANTED -> {
                return next == RenewalProposalStatus.REVOKED;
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

    public void moveTo(RenewalProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "renewal proposal", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) graceDays + (double) expiresAt) * 100.0) / 100.0;
    }

    public RenewalProposal copy() {
        return new RenewalProposal(
                code,
                label,
                capacity,
                margin,
                currency,
                glAccount,
                expiresAt,
                discount,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
