package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A bank statement audit. Its code is unique within a tenant. */
public final class BankStatementAudit {
    private final String code;
    private String title;
    private final String externalRef;
    private final boolean approved;
    private String channel;
    private final List<String> tags;
    private final String phone;
    private final double score;
    private final double amount;
    private BankStatementAuditStatus status;

    public BankStatementAudit(
            String code,
            String title,
            String externalRef,
            boolean approved,
            String channel,
            List<String> tags,
            String phone,
            double score,
            double amount,
            BankStatementAuditStatus status) {
        this.code = code;
        this.title = title;
        this.externalRef = externalRef;
        this.approved = approved;
        this.channel = channel;
        this.tags = tags;
        this.phone = phone;
        this.score = score;
        this.amount = amount;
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

    public String getExternalRef() {
        return externalRef;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getPhone() {
        return phone;
    }

    public double getScore() {
        return score;
    }

    public double getAmount() {
        return amount;
    }

    public BankStatementAuditStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementAuditStatus status) {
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

    public boolean canMoveTo(BankStatementAuditStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BankStatementAuditStatus.GRANTED || next == BankStatementAuditStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == BankStatementAuditStatus.REVOKED || next == BankStatementAuditStatus.EXPIRED;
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

    public void moveTo(BankStatementAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "bank statement audit", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedLoad() {
        return Math.round((amount - score) * 100.0) / 100.0;
    }

    public BankStatementAudit copy() {
        return new BankStatementAudit(code, title, externalRef, approved, channel, tags, phone, score, amount, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
