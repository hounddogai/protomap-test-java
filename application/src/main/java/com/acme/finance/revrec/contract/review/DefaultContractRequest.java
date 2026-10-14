package com.acme.finance.revrec.contract.review;

import com.acme.finance.kit.text.Text;

/** The record of a default contract request and its current status. */
public final class DefaultContractRequest {
    private String code;
    private String label;
    private double maximum;
    private final String region;
    private String glAccount;
    private DefaultContractRequestStatus status;

    public DefaultContractRequest(
            String code,
            String label,
            double maximum,
            String region,
            String glAccount,
            DefaultContractRequestStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.region = region;
        this.glAccount = glAccount;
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

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public String getRegion() {
        return region;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public DefaultContractRequestStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultContractRequestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultContractRequestStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == DefaultContractRequestStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(DefaultContractRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default contract request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return maximum;
    }

    public DefaultContractRequest copy() {
        return new DefaultContractRequest(code, label, maximum, region, glAccount, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
