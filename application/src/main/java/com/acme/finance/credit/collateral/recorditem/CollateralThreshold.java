package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.text.Text;

/** One collateral threshold, with what the planners need to act on it. */
public final class CollateralThreshold {
    private final String code;
    private final String title;
    private final String phone;
    private final String counterparty;
    private final String currency;
    private final double score;
    private CollateralThresholdStatus status;

    public CollateralThreshold(
            String code,
            String title,
            String phone,
            String counterparty,
            String currency,
            double score,
            CollateralThresholdStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.counterparty = counterparty;
        this.currency = currency;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getPhone() {
        return phone;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getCurrency() {
        return currency;
    }

    public double getScore() {
        return score;
    }

    public CollateralThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(CollateralThresholdStatus status) {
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

    public boolean canMoveTo(CollateralThresholdStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CollateralThresholdStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(CollateralThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("collateral threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return score;
    }

    public CollateralThreshold copy() {
        return new CollateralThreshold(code, title, phone, counterparty, currency, score, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
