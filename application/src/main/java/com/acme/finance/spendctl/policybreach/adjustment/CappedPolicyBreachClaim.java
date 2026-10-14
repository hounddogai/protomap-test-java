package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.text.Text;

/** One capped policy breach claim, with what the planners need to act on it. */
public final class CappedPolicyBreachClaim {
    private String code;
    private final String title;
    private int graceDays;
    private String currency;
    private final double amount;
    private String checksum;
    private CappedPolicyBreachClaimStatus status;

    public CappedPolicyBreachClaim(
            String code,
            String title,
            int graceDays,
            String currency,
            double amount,
            String checksum,
            CappedPolicyBreachClaimStatus status) {
        this.code = code;
        this.title = title;
        this.graceDays = graceDays;
        this.currency = currency;
        this.amount = amount;
        this.checksum = checksum;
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

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getAmount() {
        return amount;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public CappedPolicyBreachClaimStatus getStatus() {
        return status;
    }

    public void setStatus(CappedPolicyBreachClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedPolicyBreachClaimStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == CappedPolicyBreachClaimStatus.DONE;
            }
            case DONE -> {
                return next == CappedPolicyBreachClaimStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CappedPolicyBreachClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped policy breach claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedTotal() {
        return Math.round((amount - (double) graceDays) * 100.0) / 100.0;
    }

    public CappedPolicyBreachClaim copy() {
        return new CappedPolicyBreachClaim(code, title, graceDays, currency, amount, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
