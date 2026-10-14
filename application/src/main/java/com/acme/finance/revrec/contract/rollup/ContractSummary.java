package com.acme.finance.revrec.contract.rollup;

import com.acme.finance.kit.text.Text;

/** One contract summary, with what the planners need to act on it. */
public final class ContractSummary {
    private final String code;
    private final String title;
    private final double fxRate;
    private final String ownerId;
    private int expiresAt;
    private final int startsAt;
    private ContractSummaryStatus status;

    public ContractSummary(
            String code,
            String title,
            double fxRate,
            String ownerId,
            int expiresAt,
            int startsAt,
            ContractSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.fxRate = fxRate;
        this.ownerId = ownerId;
        this.expiresAt = expiresAt;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public ContractSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(ContractSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ContractSummaryStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == ContractSummaryStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ContractSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "contract summary", code);
    }

    public double projectedVolume() {
        return Math.round((double) expiresAt * fxRate * 100.0) / 100.0;
    }

    public ContractSummary copy() {
        return new ContractSummary(code, title, fxRate, ownerId, expiresAt, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
