package com.acme.finance.taxops.taxlot.tier;

import com.acme.finance.kit.text.Text;

/** One tax lot group, with what the planners need to act on it. */
public final class TaxLotGroup {
    private final String code;
    private String title;
    private String currency;
    private int version;
    private int tenorDays;
    private TaxLotGroupStatus status;

    public TaxLotGroup(
            String code,
            String title,
            String currency,
            int version,
            int tenorDays,
            TaxLotGroupStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.version = version;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public TaxLotGroupStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotGroupStatus status) {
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

    public boolean canMoveTo(TaxLotGroupStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == TaxLotGroupStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == TaxLotGroupStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(TaxLotGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveValue() {
        return Math.round(((double) version - (double) tenorDays) * 100.0) / 100.0;
    }

    public TaxLotGroup copy() {
        return new TaxLotGroup(code, title, currency, version, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
