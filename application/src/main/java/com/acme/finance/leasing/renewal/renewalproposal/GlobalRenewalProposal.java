package com.acme.finance.leasing.renewal.renewalproposal;

import com.acme.finance.kit.text.Text;

/** One global renewal proposal, with what the planners need to act on it. */
public final class GlobalRenewalProposal {
    private String code;
    private String name;
    private String country;
    private final String region;
    private final String source;
    private double principal;
    private GlobalRenewalProposalStatus status;

    public GlobalRenewalProposal(
            String code,
            String name,
            String country,
            String region,
            String source,
            double principal,
            GlobalRenewalProposalStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.region = region;
        this.source = source;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getRegion() {
        return region;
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

    public GlobalRenewalProposalStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalRenewalProposalStatus status) {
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

    public boolean canMoveTo(GlobalRenewalProposalStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == GlobalRenewalProposalStatus.GRANTED || next == GlobalRenewalProposalStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == GlobalRenewalProposalStatus.REVOKED;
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

    public void moveTo(GlobalRenewalProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global renewal proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double measuredValue() {
        return principal;
    }

    public GlobalRenewalProposal copy() {
        return new GlobalRenewalProposal(code, name, country, region, source, principal, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
