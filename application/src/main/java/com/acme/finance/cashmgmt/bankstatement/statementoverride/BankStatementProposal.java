package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.text.Text;

/** One bank statement proposal, with what the planners need to act on it. */
public final class BankStatementProposal {
    private final String code;
    private final String title;
    private final double ceiling;
    private final String locale;
    private int version;
    private final String reviewer;
    private final double fxRate;
    private final String entityCode;
    private int createdAt;
    private final boolean active;
    private final double principal;
    private BankStatementProposalStatus status;

    public BankStatementProposal(
            String code,
            String title,
            double ceiling,
            String locale,
            int version,
            String reviewer,
            double fxRate,
            String entityCode,
            int createdAt,
            boolean active,
            double principal,
            BankStatementProposalStatus status) {
        this.code = code;
        this.title = title;
        this.ceiling = ceiling;
        this.locale = locale;
        this.version = version;
        this.reviewer = reviewer;
        this.fxRate = fxRate;
        this.entityCode = entityCode;
        this.createdAt = createdAt;
        this.active = active;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getLocale() {
        return locale;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isActive() {
        return active;
    }

    public double getPrincipal() {
        return principal;
    }

    public BankStatementProposalStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementProposalStatus status) {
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

    public boolean canMoveTo(BankStatementProposalStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BankStatementProposalStatus.REVOKED || next == BankStatementProposalStatus.EXPIRED;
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
                return next == BankStatementProposalStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "bank statement proposal", code);
    }

    public double weightedTotal() {
        return Math.round(((double) createdAt + (double) version) * 100.0) / 100.0;
    }

    public BankStatementProposal copy() {
        return new BankStatementProposal(
                code,
                title,
                ceiling,
                locale,
                version,
                reviewer,
                fxRate,
                entityCode,
                createdAt,
                active,
                principal,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
