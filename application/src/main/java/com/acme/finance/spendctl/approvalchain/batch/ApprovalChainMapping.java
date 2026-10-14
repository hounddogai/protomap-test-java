package com.acme.finance.spendctl.approvalchain.batch;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One approval chain mapping, with what the planners need to act on it. */
public final class ApprovalChainMapping {
    private final String code;
    private final String name;
    private final String fiscalPeriod;
    private final List<String> tags;
    private final String source;
    private final String segment;
    private final int quantity;
    private ApprovalChainMappingStatus status;

    public ApprovalChainMapping(
            String code,
            String name,
            String fiscalPeriod,
            List<String> tags,
            String source,
            String segment,
            int quantity,
            ApprovalChainMappingStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.tags = tags;
        this.source = source;
        this.segment = segment;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getSource() {
        return source;
    }

    public String getSegment() {
        return segment;
    }

    public int getQuantity() {
        return quantity;
    }

    public ApprovalChainMappingStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ApprovalChainMappingStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ApprovalChainMappingStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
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

    public ApprovalChainMapping copy() {
        return new ApprovalChainMapping(code, name, fiscalPeriod, tags, source, segment, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
