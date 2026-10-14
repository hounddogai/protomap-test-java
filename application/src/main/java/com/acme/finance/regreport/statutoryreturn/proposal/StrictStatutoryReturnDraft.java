package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.kit.text.Text;

/** A strict statutory return draft as the statutory return team keeps it. */
public final class StrictStatutoryReturnDraft {
    private final String code;
    private String name;
    private final boolean visible;
    private double approvalLimit;
    private int createdAt;
    private String fiscalPeriod;
    private final double principal;
    private final int startsAt;
    private String country;
    private StrictStatutoryReturnDraftStatus status;

    public StrictStatutoryReturnDraft(
            String code,
            String name,
            boolean visible,
            double approvalLimit,
            int createdAt,
            String fiscalPeriod,
            double principal,
            int startsAt,
            String country,
            StrictStatutoryReturnDraftStatus status) {
        this.code = code;
        this.name = name;
        this.visible = visible;
        this.approvalLimit = approvalLimit;
        this.createdAt = createdAt;
        this.fiscalPeriod = fiscalPeriod;
        this.principal = principal;
        this.startsAt = startsAt;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public StrictStatutoryReturnDraftStatus getStatus() {
        return status;
    }

    public void setStatus(StrictStatutoryReturnDraftStatus status) {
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

    public boolean canMoveTo(StrictStatutoryReturnDraftStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictStatutoryReturnDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict statutory return draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "strict statutory return draft", code);
    }

    public double projectedVolume() {
        return Math.round((principal + (double) createdAt) * 100.0) / 100.0;
    }

    public StrictStatutoryReturnDraft copy() {
        return new StrictStatutoryReturnDraft(
                code,
                name,
                visible,
                approvalLimit,
                createdAt,
                fiscalPeriod,
                principal,
                startsAt,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
