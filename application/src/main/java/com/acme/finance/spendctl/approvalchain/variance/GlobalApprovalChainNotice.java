package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A global approval chain notice as the approval chain team keeps it. */
public final class GlobalApprovalChainNotice {
    private final String code;
    private final String title;
    private final String currency;
    private final String channel;
    private final String summary;
    private final List<String> tags;
    private final String category;
    private final String fiscalPeriod;
    private final boolean visible;
    private final boolean approved;
    private final double amount;
    private GlobalApprovalChainNoticeStatus status;

    public GlobalApprovalChainNotice(
            String code,
            String title,
            String currency,
            String channel,
            String summary,
            List<String> tags,
            String category,
            String fiscalPeriod,
            boolean visible,
            boolean approved,
            double amount,
            GlobalApprovalChainNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.currency = currency;
        this.channel = channel;
        this.summary = summary;
        this.tags = tags;
        this.category = category;
        this.fiscalPeriod = fiscalPeriod;
        this.visible = visible;
        this.approved = approved;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCurrency() {
        return currency;
    }

    public String getChannel() {
        return channel;
    }

    public String getSummary() {
        return summary;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCategory() {
        return category;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getAmount() {
        return amount;
    }

    public GlobalApprovalChainNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalApprovalChainNoticeStatus status) {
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

    public boolean canMoveTo(GlobalApprovalChainNoticeStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == GlobalApprovalChainNoticeStatus.REVOKED || next == GlobalApprovalChainNoticeStatus.EXPIRED;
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
                return next == GlobalApprovalChainNoticeStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(GlobalApprovalChainNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global approval chain notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "global approval chain notice", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return amount;
    }

    public GlobalApprovalChainNotice copy() {
        return new GlobalApprovalChainNotice(
                code,
                title,
                currency,
                channel,
                summary,
                tags,
                category,
                fiscalPeriod,
                visible,
                approved,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
