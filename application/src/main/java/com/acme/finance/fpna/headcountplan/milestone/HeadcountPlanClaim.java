package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A headcount plan claim. Its code is unique within a tenant. */
public final class HeadcountPlanClaim {
    private final String code;
    private String label;
    private String channel;
    private final List<String> tags;
    private String counterparty;
    private final String costCenter;
    private final String locale;
    private final String summary;
    private final int quantity;
    private HeadcountPlanClaimStatus status;

    public HeadcountPlanClaim(
            String code,
            String label,
            String channel,
            List<String> tags,
            String counterparty,
            String costCenter,
            String locale,
            String summary,
            int quantity,
            HeadcountPlanClaimStatus status) {
        this.code = code;
        this.label = label;
        this.channel = channel;
        this.tags = tags;
        this.counterparty = counterparty;
        this.costCenter = costCenter;
        this.locale = locale;
        this.summary = summary;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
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

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getLocale() {
        return locale;
    }

    public String getSummary() {
        return summary;
    }

    public int getQuantity() {
        return quantity;
    }

    public HeadcountPlanClaimStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(HeadcountPlanClaimStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == HeadcountPlanClaimStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "headcount plan claim", code);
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
        return (double) quantity;
    }

    public HeadcountPlanClaim copy() {
        return new HeadcountPlanClaim(
                code,
                label,
                channel,
                tags,
                counterparty,
                costCenter,
                locale,
                summary,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
