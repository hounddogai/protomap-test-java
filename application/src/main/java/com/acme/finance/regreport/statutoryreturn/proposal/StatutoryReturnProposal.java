package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.kit.text.Text;

/** A statutory return proposal as the statutory return team keeps it. */
public final class StatutoryReturnProposal {
    private String code;
    private final String title;
    private String source;
    private final int capacity;
    private final String timezone;
    private final String checksum;
    private final String fiscalPeriod;
    private final String currency;
    private int updatedAt;
    private final int limit;
    private final String entityCode;
    private StatutoryReturnProposalStatus status;

    public StatutoryReturnProposal(
            String code,
            String title,
            String source,
            int capacity,
            String timezone,
            String checksum,
            String fiscalPeriod,
            String currency,
            int updatedAt,
            int limit,
            String entityCode,
            StatutoryReturnProposalStatus status) {
        this.code = code;
        this.title = title;
        this.source = source;
        this.capacity = capacity;
        this.timezone = timezone;
        this.checksum = checksum;
        this.fiscalPeriod = fiscalPeriod;
        this.currency = currency;
        this.updatedAt = updatedAt;
        this.limit = limit;
        this.entityCode = entityCode;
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

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getCurrency() {
        return currency;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getLimit() {
        return limit;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public StatutoryReturnProposalStatus getStatus() {
        return status;
    }

    public void setStatus(StatutoryReturnProposalStatus status) {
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

    public boolean canMoveTo(StatutoryReturnProposalStatus next) {
        switch (status) {
            case OPEN -> {
                return next == StatutoryReturnProposalStatus.IN_REVIEW;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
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
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StatutoryReturnProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("statutory return proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedTotal() {
        return Math.round(((double) capacity + (double) updatedAt) * 100.0) / 100.0;
    }

    public StatutoryReturnProposal copy() {
        return new StatutoryReturnProposal(
                code,
                title,
                source,
                capacity,
                timezone,
                checksum,
                fiscalPeriod,
                currency,
                updatedAt,
                limit,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
