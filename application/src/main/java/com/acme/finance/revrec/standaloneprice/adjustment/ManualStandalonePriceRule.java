package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.text.Text;

/** One manual standalone price rule, with what the planners need to act on it. */
public final class ManualStandalonePriceRule {
    private final String code;
    private String title;
    private String region;
    private final String locale;
    private final int quantity;
    private ManualStandalonePriceRuleStatus status;

    public ManualStandalonePriceRule(
            String code,
            String title,
            String region,
            String locale,
            int quantity,
            ManualStandalonePriceRuleStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.locale = locale;
        this.quantity = quantity;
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

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getLocale() {
        return locale;
    }

    public int getQuantity() {
        return quantity;
    }

    public ManualStandalonePriceRuleStatus getStatus() {
        return status;
    }

    public void setStatus(ManualStandalonePriceRuleStatus status) {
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

    public boolean canMoveTo(ManualStandalonePriceRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ManualStandalonePriceRuleStatus.COMPLETED || next == ManualStandalonePriceRuleStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == ManualStandalonePriceRuleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ManualStandalonePriceRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual standalone price rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "manual standalone price rule", code);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public ManualStandalonePriceRule copy() {
        return new ManualStandalonePriceRule(code, title, region, locale, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
