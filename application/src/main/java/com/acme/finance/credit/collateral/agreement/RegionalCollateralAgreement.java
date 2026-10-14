package com.acme.finance.credit.collateral.agreement;

import com.acme.finance.kit.text.Text;

/** A regional collateral agreement as the collateral team keeps it. */
public final class RegionalCollateralAgreement {
    private final String code;
    private final String name;
    private final double taxRate;
    private final int retries;
    private final int priority;
    private final String locale;
    private final String country;
    private final int limit;
    private final double principal;
    private final double discount;
    private RegionalCollateralAgreementStatus status;

    public RegionalCollateralAgreement(
            String code,
            String name,
            double taxRate,
            int retries,
            int priority,
            String locale,
            String country,
            int limit,
            double principal,
            double discount,
            RegionalCollateralAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.retries = retries;
        this.priority = priority;
        this.locale = locale;
        this.country = country;
        this.limit = limit;
        this.principal = principal;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getRetries() {
        return retries;
    }

    public int getPriority() {
        return priority;
    }

    public String getLocale() {
        return locale;
    }

    public String getCountry() {
        return country;
    }

    public int getLimit() {
        return limit;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getDiscount() {
        return discount;
    }

    public RegionalCollateralAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalCollateralAgreementStatus status) {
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

    public boolean canMoveTo(RegionalCollateralAgreementStatus next) {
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
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == RegionalCollateralAgreementStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RegionalCollateralAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional collateral agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedTotal() {
        return Math.round((discount + (double) priority) * 100.0) / 100.0;
    }

    public RegionalCollateralAgreement copy() {
        return new RegionalCollateralAgreement(
                code,
                name,
                taxRate,
                retries,
                priority,
                locale,
                country,
                limit,
                principal,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
