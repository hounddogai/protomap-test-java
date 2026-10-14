package com.acme.finance.leasing.renewal.draft;

import com.acme.finance.kit.text.Text;

/** The record of a renewal template and its current status. */
public final class RenewalTemplate {
    private String code;
    private String title;
    private final String glAccount;
    private final String source;
    private double principal;
    private final String country;
    private RenewalTemplateStatus status;

    public RenewalTemplate(
            String code,
            String title,
            String glAccount,
            String source,
            double principal,
            String country,
            RenewalTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.source = source;
        this.principal = principal;
        this.country = country;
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

    public String getSource() {
        return source;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getCountry() {
        return country;
    }

    public RenewalTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalTemplateStatus status) {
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

    public boolean canMoveTo(RenewalTemplateStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == RenewalTemplateStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(RenewalTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "renewal template", code);
    }

    public double measuredValue() {
        return principal;
    }

    public RenewalTemplate copy() {
        return new RenewalTemplate(code, title, glAccount, source, principal, country, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
