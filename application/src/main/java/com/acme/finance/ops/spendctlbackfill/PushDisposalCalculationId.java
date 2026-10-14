package com.acme.finance.ops.spendctlbackfill;

import com.acme.assets.v1.DisposalCalculationServiceGrpc;
import com.acme.assets.v1.ExplainDisposalCalculationRequest;
import com.acme.configuration.v1.ConfigSetQueryServiceGrpc;
import com.acme.configuration.v1.SummarizeConfigSetsRequest;
import com.acme.customers.v1.Customer;
import com.acme.customers.v1.CustomerCalculationServiceGrpc;
import com.acme.customers.v1.QuoteCustomerRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.pipelines.v1.Pipeline;
import com.acme.pipelines.v1.PipelineCalculationServiceGrpc;
import com.acme.pipelines.v1.SimulatePipelineRequest;
import java.util.Map;

/** Reads acme.assets.v1.DisposalCalculationService/ExplainDisposalCalculation and hands what it keeps to the destination of its kind. */
final class PushDisposalCalculationId {
    private PushDisposalCalculationId() {}

    /** What the job keeps of each ExplainDisposalCalculation response. */
    record Row(String disposalId, String message, String status, String referenceId) {}

    /** Where the job hands each row. */
    interface Destination {
        void apply(Row row);
    }

    /** Hands rows to acme.customers.v1.CustomerCalculationService. */
    static final class CustomerCalculationDestination implements Destination {
        private final CustomerCalculationServiceGrpc.CustomerCalculationServiceBlockingStub stub;

        CustomerCalculationDestination(ChannelRegistry channels) {
            this.stub = CustomerCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerCalculationService"));
        }

        @Override
        public void apply(Row row) {
            stub.quoteCustomer(QuoteCustomerRequest.newBuilder()
                    .setCustomer(Customer.newBuilder().setCustomerId(row.message()))
                    .setDetails(QuoteCustomerRequest.Details.newBuilder().setCurrencyCode(row.disposalId()))
                    .setReason(row.status())
                    .build());
        }
    }

    /** Passes rows to acme.configuration.v1.ConfigSetQueryService. */
    static final class ConfigSetQueryDestination implements Destination {
        private final ConfigSetQueryServiceGrpc.ConfigSetQueryServiceBlockingStub stub;

        ConfigSetQueryDestination(ChannelRegistry channels) {
            this.stub = ConfigSetQueryServiceGrpc.newBlockingStub(channels.lookup("acme.configuration.v1.ConfigSetQueryService"));
        }

        @Override
        public void apply(Row row) {
            stub.summarizeConfigSets(SummarizeConfigSetsRequest.newBuilder()
                    .setDetails(SummarizeConfigSetsRequest.Details.newBuilder().setFormat(row.referenceId()))
                    .setReason(row.status())
                    .setConfigSetId(row.message())
                    .build());
        }
    }

    /** Sends rows to acme.pipelines.v1.PipelineCalculationService. */
    static final class PipelineCalculationDestination implements Destination {
        private final PipelineCalculationServiceGrpc.PipelineCalculationServiceBlockingStub stub;

        PipelineCalculationDestination(ChannelRegistry channels) {
            this.stub = PipelineCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.pipelines.v1.PipelineCalculationService"));
        }

        @Override
        public void apply(Row row) {
            stub.simulatePipeline(SimulatePipelineRequest.newBuilder()
                    .setPipelineId(row.referenceId())
                    .setPipeline(Pipeline.newBuilder().setTitle(row.disposalId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = DisposalCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DisposalCalculationService"));
        var reply = reader.explainDisposalCalculation(ExplainDisposalCalculationRequest.newBuilder().setReason("default-push-disposal-calculation-id").build());
        Row row = new Row(
                reply.getDisposal().getDisposalId(),
                reply.getOutcome().getMessage(),
                reply.getResult().getStatus(),
                Text.normalize(reply.getOutcome().getReferenceId()));
        Map<String, Destination> registry = Map.of(
                "customer-calculation", new CustomerCalculationDestination(channels),
                "config-set-query", new ConfigSetQueryDestination(channels),
                "pipeline-calculation", new PipelineCalculationDestination(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("pipeline-calculation")) {
                continue;
            }
            registry.get(kind).apply(row);
        }
    }
}
